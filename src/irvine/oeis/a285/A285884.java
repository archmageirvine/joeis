package irvine.oeis.a285;

import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.UlamMembership;

/**
 * A285884 For n =&gt; 1, the number of distinct summands u and v that can be used in the representation of n as u+v, where u and v are two (possibly equal) Ulam numbers A002858.
 * @author Gregory Morse
 */
public class A285884 extends LambdaSequence {

  /** Construct the sequence. */
  public A285884() {
    super(1, new UlamMembership()::orderedPairs);
  }
}
