package irvine.oeis.a103;

import irvine.oeis.InverseSequence;

/**
 * A103866 Inverse permutation to sequence A103864.
 * @author Gregory Morse
 */
public class A103866 extends InverseSequence {

  /** Construct the sequence. */
  public A103866() {
    super(1, 1, new A103864());
  }
}
