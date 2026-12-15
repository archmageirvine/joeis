package irvine.oeis.a331;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a016.A016754;

/**
 * A331918
 * @author Gregory Morse
 */
public class A331918 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A331918() {
    super(new A016754());
  }
}
