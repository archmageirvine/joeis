package irvine.oeis.a387;

import irvine.oeis.FilterPositionSequence;

/**
 * A387382 Numbers k such that there exists a prime p for which p+x_1, ..., p+x_1+...+x_j are prime, where (x_1, ..., x_j) is the k-th composition in graded reverse lexicographic order ("standard order", see A066099), i.e., such that A387381(k) != 0.
 * @author Gregory Morse
 */
public class A387382 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A387382() {
    super(1, 0, new A387381(), k -> !k.isZero());
  }
}
