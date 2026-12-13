package irvine.oeis.a351;

import irvine.oeis.FilterSequence;
import irvine.oeis.a228.A228058;
import irvine.oeis.a347.A347874;

/**
 * A351574 Terms of A228058 missing from A347874.
 * @author Gregory Morse
 */
public class A351574 extends FilterSequence {

  /** Construct the sequence. */
  public A351574() {
    super(1, new A228058(), n -> !A347874.matches(n));
  }
}
