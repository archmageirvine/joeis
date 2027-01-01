package irvine.oeis.a156;

import irvine.oeis.InterleaveSequence;
import irvine.oeis.a022.A022941;
import irvine.oeis.a143.A143344;

/**
 * A156031 Alternate A022941 and A143344.
 * @author Gregory Morse
 */
public class A156031 extends InterleaveSequence {

  /** Construct the sequence. */
  public A156031() {
    super(1, new A143344(), new A022941().skip(1));
  }
}
