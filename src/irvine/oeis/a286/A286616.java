package irvine.oeis.a286;

import irvine.oeis.triangle.Transpose;

/**
 * A286616 Transpose of square array A286615.
 * @author Gregory Morse
 */
public class A286616 extends Transpose {

  /** Construct the sequence. */
  public A286616() {
    super(1, new A286615());
  }
}
