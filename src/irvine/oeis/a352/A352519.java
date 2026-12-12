package irvine.oeis.a352;

import irvine.oeis.PrimePowerMergeSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a006.A006450;

/**
 * A352519
 * @author Gregory Morse
 */
public class A352519 extends PrimePowerMergeSequence {

  /** Construct the sequence. */
  public A352519() {
    super(new A006450(), new A000040());
  }
}
