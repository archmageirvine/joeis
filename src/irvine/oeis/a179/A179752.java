package irvine.oeis.a179;

import irvine.oeis.CatalanTreeHeight;
import irvine.oeis.a014.A014486;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179752 Maximum depth of parenthesizations encoded by A014486, or correspondingly, maximum height for the equivalent general trees.
 * @author Gregory Morse
 */
public class A179752 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A179752() {
    super(new A014486(), CatalanTreeHeight::ordered);
  }
}
