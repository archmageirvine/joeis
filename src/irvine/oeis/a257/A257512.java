package irvine.oeis.a257;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a213.A213714;
import irvine.oeis.a213.A213723;

/**
 * A257512 Those vertices of the binary beanstalk whose children are both leaves.
 * @author Gregory Morse
 */
public class A257512 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A257512() {
    super(1, 1, new A213723().skip(1), k -> !k.isZero() && A213714.inverse(k.longValueExact()) == 0 && A213714.inverse(k.longValueExact() + 1) == 0);
  }
}
