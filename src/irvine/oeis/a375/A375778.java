package irvine.oeis.a375;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a372.A372307;

/**
 * A375778 Number of multiset permutations of {{1}^n, {2}^n, ..., {n}^n} with no fixed points.
 * @author Gregory Morse
 */
public class A375778 extends LambdaSequence {

  /** Construct the sequence. */
  public A375778() {
    super(0, n -> A372307.count(Math.toIntExact(n), Math.toIntExact(n)));
  }
}
