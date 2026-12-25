package irvine.oeis.a351;

import irvine.oeis.FilterSequence;

/**
 * A351896 Numbers k such that k and k+2 both have an equal number of odd and even digits in their factorial-base representations.
 * @author Gregory Morse
 */
public class A351896 extends FilterSequence {

  /** Construct the sequence. */
  public A351896() {
    super(1, new A351895(), n -> A351895.balanced(n.add(2)));
  }
}
