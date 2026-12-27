package irvine.oeis.a189;

import irvine.oeis.LambdaSequence;

/**
 * A189972 Number of 3:4:5 proportioned triangles on a (n+1)X(n+1) grid.
 * @author Gregory Morse
 */
public class A189972 extends LambdaSequence {

  /** Construct the sequence. */
  public A189972() {
    super(1, n -> A189885.count(Math.toIntExact(n), Math.toIntExact(n), 3, 4));
  }
}
