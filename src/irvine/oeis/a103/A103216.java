package irvine.oeis.a103;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.a008.A008784;

/**
 * A103216 Members of A103215 not in A008784.
 * @author Gregory Morse
 */
public class A103216 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A103216() {
    super(1, new A103215(), new A008784());
  }
}
