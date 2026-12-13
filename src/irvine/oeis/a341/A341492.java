package irvine.oeis.a341;

import irvine.oeis.a088.A088178;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A341492
 * @author Gregory Morse
 */
public class A341492 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A341492() {
    super(1, new A088178());
  }
}
