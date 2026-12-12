package irvine.oeis.a262;

import irvine.oeis.a075.A075348;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A262663 Inverse permutation to A075348.
 * @author Gregory Morse
 */
public class A262663 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A262663() {
    super(1, new A075348());
  }
}
