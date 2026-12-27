package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122618 a(n) = n_n, where "N_b" denotes "N read in base b": if N = Sum c_i 10^i then N_b = Sum c_i b^i.
 * @author Gregory Morse
 */
public class A122618 extends LambdaSequence {

  // Evaluate the decimal digit polynomial even when some digits exceed the base.
  static Z read(final Z value, final Z base) {
    final String s = value.toString();
    Z res = Z.ZERO;
    for (int k = 0; k < s.length(); ++k) {
      res = res.multiply(base).add(s.charAt(k) - '0');
    }
    return res;
  }

  static Z read(final Z value) {
    return read(value, value);
  }

  /** Construct the sequence. */
  public A122618() {
    super(1, n -> read(Z.valueOf(n)));
  }
}
