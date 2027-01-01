package irvine.oeis.a293;

import irvine.oeis.transform.MultiTransformSequence;

/**
 * A293974 Row sums of antidiagonals of the Sierpinski carpet A153490.
 * @author Gregory Morse
 */
public class A293974 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A293974() {
    super(1, (self, n) -> {
      // Allowed ternary digit pairs have generating polynomial 1+2x+2x^2+2x^3+x^4.
      final long m = (n - 1) / 3;
      switch ((int) ((n - 1) % 3)) {
        case 0:
          return self.a(m + 1).add(self.a(m).multiply2());
        case 1:
          return self.a(m + 1).multiply2().add(self.a(m));
        default:
          return self.a(m + 1).multiply2();
      }
    }, "1,2,2");
  }
}
