package irvine.oeis.a295;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.InterleaveSequence;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A295562 List of numbers whose middle Fibonomial coefficient (2n,n)_F is prime to 105.
 * @author Gregory Morse
 */
public class A295562 extends FilterSequence {

  /** Construct the sequence. */
  public A295562() {
    super(1, new InterleaveSequence(
      new SimpleTransformSequence(new A001477(), A295562::ternaryBase),
      new SimpleTransformSequence(new A001477(), k -> ternaryBase(k).add(1))), A295562::is);
  }

  private static Z ternaryBase(final Z k) {
    return new Z(k.toString(2), 3).multiply(4);
  }

  private static boolean withoutDoublingCarry(Z n, final int base) {
    while (!n.isZero()) {
      final Z[] d = n.divideAndRemainder(Z.valueOf(base));
      if (d[1].intValue() > base / 2) {
        return false;
      }
      n = d[0];
    }
    return true;
  }

  private static boolean is(final Z n) {
    // At p = 3, 5 and 7 the Fibonacci ranks are 4, 5 and 8. Divisibility
    // is equivalent to a carry while doubling in the corresponding base.
    return !n.isZero() && n.mod(8) < 2 && withoutDoublingCarry(n, 5) && withoutDoublingCarry(n.divide(8), 7);
  }
}
