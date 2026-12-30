package irvine.oeis.a378;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;

/**
 * A378872 Discriminant of the minimal polynomial of a number whose continued fraction expansion has periodic part given by the n-th composition (in standard order).
 * @author Gregory Morse
 */
public class A378872 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A378872() {
    super(1, 1, parts -> {
      Z a = Z.ONE;
      Z b = Z.ZERO;
      Z c = Z.ZERO;
      Z d = Z.ONE;
      for (final int k : parts) {
        final Z u = a.multiply(k).add(b);
        final Z v = c.multiply(k).add(d);
        b = a;
        d = c;
        a = u;
        c = v;
      }
      // Primitive part of c*x^2 + (d-a)*x - b.
      final Z delta = d.subtract(a);
      return delta.square().add(b.multiply(c).shiftLeft(2)).divide(delta.gcd(b).gcd(c).square());
    });
  }
}
