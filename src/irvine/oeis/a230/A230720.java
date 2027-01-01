package irvine.oeis.a230;

import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003071;

/**
 * A230720 Even sorting numbers, cf. A003071.
 * @author Gregory Morse
 */
public class A230720 extends FilterSequence {

  /** Construct the sequence. */
  public A230720() {
    super(1, new A003071(), n -> n.isEven());
  }
}
