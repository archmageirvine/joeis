package irvine.oeis.a391;

import irvine.oeis.a001.A001246;
import irvine.oeis.transform.InvertTransform;

/**
 * A391955 Number of pairs of Dyck paths of length 2*n touching the axis at the same points.
 * @author Gregory Morse
 */
public class A391955 extends InvertTransform {

  /** Construct the sequence. */
  public A391955() {
    super(0, new A001246().prepend(0));
  }
}
