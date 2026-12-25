package irvine.oeis.a266;

import irvine.oeis.UnionSequence;
import irvine.oeis.a110.A110784;

/**
 * A266140 Palindromes such that removing at most one digit will result in a term in A110784.
 * @author Gregory Morse
 */
public class A266140 extends UnionSequence {

  /** Construct the sequence. */
  public A266140() {
    super(new A110784(), new A266139());
  }
}
