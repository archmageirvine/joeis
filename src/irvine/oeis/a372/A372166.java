package irvine.oeis.a372;

import irvine.oeis.InverseSequence;
import irvine.oeis.a371.A371985;

/**
 * A372166 Inverse permutation to A371985.
 * @author Gregory Morse
 */
public class A372166 extends InverseSequence {

  /** Construct the sequence. */
  public A372166() {
    super(1, new A371985());
  }
}
