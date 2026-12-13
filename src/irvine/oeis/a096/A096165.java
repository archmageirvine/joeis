package irvine.oeis.a096;

import irvine.oeis.PrimePowerMergeSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a000.A000961;

/**
 * A096165 Prime powers with exponents that are themselves prime powers.
 * @author Gregory Morse
 */
public class A096165 extends PrimePowerMergeSequence {

  /** Construct the sequence. */
  public A096165() {
    super(new A000040(), new A000961());
  }
}
