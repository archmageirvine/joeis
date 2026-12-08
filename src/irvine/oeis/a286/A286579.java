package irvine.oeis.a286;

import irvine.oeis.a112.A112049;
import irvine.oeis.transform.OrdinalTransformSequence;

/**
 * A286579 Ordinal transform of A112049.
 * @author Gregory Morse
 */
public class A286579 extends OrdinalTransformSequence {

  /** Construct the sequence. */
  public A286579() {
    super(1, new A112049());
  }
}
