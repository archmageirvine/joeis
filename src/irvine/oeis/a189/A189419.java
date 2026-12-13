package irvine.oeis.a189;

import irvine.oeis.a114.A114183;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A189419 Inverse permutation to A114183.
 * @author Gregory Morse
 */
public class A189419 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A189419() {
    super(1, new A114183());
  }
}
