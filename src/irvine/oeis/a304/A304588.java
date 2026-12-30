package irvine.oeis.a304;

import irvine.oeis.LongestRepeatedBinaryBlock;
import irvine.oeis.a010.A010060;

/**
 * A304588 Length of shortest prefix of the Thue-Morse word (A010060) such that some length-n block appears twice.
 * @author Gregory Morse
 */
public class A304588 extends LongestRepeatedBinaryBlock {

  /** Construct the sequence. */
  public A304588() {
    super(new A010060(), true);
  }
}
