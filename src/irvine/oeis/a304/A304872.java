package irvine.oeis.a304;

import irvine.oeis.InverseSequence;
import irvine.oeis.a298.A298196;

/**
 * A304872 Inverse permutation to A298196.
 * @author Gregory Morse
 */
public class A304872 extends InverseSequence {

  /** Construct the sequence. */
  public A304872() {
    super(1, 1, new A298196());
  }
}
