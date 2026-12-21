package irvine.oeis.a261;

import irvine.oeis.a189.A189718;
import irvine.oeis.transform.PivotedHankelTransform;

/**
 * A261817 Hankel determinants of order n for the sequence A189718.
 * @author Gregory Morse
 */
public class A261817 extends PivotedHankelTransform {

  /** Construct the sequence. */
  public A261817() {
    super(new A189718());
  }
}
