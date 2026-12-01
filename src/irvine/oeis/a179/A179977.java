package irvine.oeis.a179;

import irvine.oeis.InverseSequence;
import irvine.oeis.a108.A108971;

/**
 * A179977 Inverse permutation to A108971.
 * @author Gregory Morse
 */
public class A179977 extends InverseSequence {

  /** Construct the sequence. */
  public A179977() {
    super(1, 1, new A108971());
  }
}
