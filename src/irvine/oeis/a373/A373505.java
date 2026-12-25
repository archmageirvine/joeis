package irvine.oeis.a373;

import irvine.oeis.FilterSequence;
import irvine.oeis.a351.A351895;

/**
 * A373505 Numbers k such that k and k+1 both have an equal number of odd and even digits in their factorial-base representations.
 * @author Gregory Morse
 */
public class A373505 extends FilterSequence {

  /** Construct the sequence. */
  public A373505() {
    super(1, new A351895(), n -> A351895.balanced(n.add(1)));
  }
}
