package irvine.oeis.a145;

import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;

/**
 * A145017 Squarefree positive integers k for which k-(floor(sqrt(k)))^2 is a perfect square.
 * @author Gregory Morse
 */
public class A145017 extends FilterSequence {

  /** Construct the sequence. */
  public A145017() {
    super(1, new A005117(), n -> n.subtract(n.sqrt().square()).isSquare());
  }
}
