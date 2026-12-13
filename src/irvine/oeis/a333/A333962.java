package irvine.oeis.a333;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.a025.A025487;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A333962 a(n) = A330575(A025487(n)).
 * @author Gregory Morse
 */
public class A333962 extends SimpleTransformSequence {

  private static Z sum(final Z n) {
    if (n.isOne()) {
      return Z.ONE;
    }
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    final int[] radices = new int[primes.length];
    final int[] strides = new int[primes.length];
    int size = 1;
    for (int i = 0; i < primes.length; ++i) {
      strides[i] = size;
      radices[i] = fs.getExponent(primes[i]) + 1;
      size = Math.multiplyExact(size, radices[i]);
    }
    final Z[] value = new Z[size];
    final Z[][] prefixes = new Z[primes.length][size];
    Z result = Z.ONE;
    for (int v = 0; v < size; ++v) {
      Z divisor = null;
      Z proper = Z.ZERO;
      for (int i = 0; i < primes.length; ++i) {
        if (v / strides[i] % radices[i] != 0) {
          if (divisor == null) {
            divisor = value[v - strides[i]].multiply(primes[i]);
          }
          // Disjoint prefix boxes: largest coordinate at which the
          // exponent vector of a proper divisor is smaller.
          proper = proper.add(prefixes[i][v - strides[i]]);
        }
      }
      value[v] = divisor == null ? Z.ONE : divisor;
      result = value[v].add(proper);
      Z partial = result;
      for (int i = 0; i < primes.length; ++i) {
        if (v / strides[i] % radices[i] != 0) {
          partial = partial.add(prefixes[i][v - strides[i]]);
        }
        prefixes[i][v] = partial;
      }
    }
    return result;
  }

  /** Construct the sequence. */
  public A333962() {
    super(1, new A025487(), A333962::sum);
  }
}
