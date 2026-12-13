package irvine.oeis.a396;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a321.A321793;

/**
 * A396910 Least k such that the set {J(n,1),J(n,2),...,J(n,k)} equals {1,2,...,n}, where J(n,k) is the Josephus survivor.
 * @author Gregory Morse
 */
public class A396910 extends LambdaSequence {

  /** Construct the sequence. */
  public A396910() {
    super(1, n -> A321793.record(Math.toIntExact(n), 1));
  }
}
