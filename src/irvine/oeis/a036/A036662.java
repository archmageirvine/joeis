package irvine.oeis.a036;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A036662 Shapes of height-balanced AVL trees of height at most 5 with n nodes.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A036662 extends FiniteSequence {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  /**
   * Construct the sequence.
   * @param height maximum height
   */
  protected A036662(final int height) {
    super(0, FINITE, new Z[0]);
    // As in A143897, size counts external nodes (leaves).
    Polynomial<Z> previous = RING.zero();
    Polynomial<Z> current = RING.x();
    Polynomial<Z> total = current;
    for (int h = 1; h <= height; ++h) {
      // One subtree has height h-1 and the other has height h-1 or h-2.
      final Polynomial<Z> next = RING.multiply(current, RING.add(current, RING.multiply(previous, Z.TWO)));
      previous = current;
      current = next;
      total = RING.add(total, current);
    }
    total.forEach(this::add);
  }

  /** Construct the sequence. */
  public A036662() {
    this(5);
  }
}
