package irvine.oeis.a358;

import irvine.oeis.a357.A357974;
import irvine.oeis.a357.A357996;

/**
 * A358000 a(n) is the number of times in the format hh:mm that can be represented in a 7-segment display by using only n segments (version A277116).
 * @author Georg Fischer, Gregory Morse
 */
public class A358000 extends A357996 {

  /** Construct the sequence. */
  public A358000() {
    super(new A357974());
  }
}
