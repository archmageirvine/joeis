package irvine.oeis.a332;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a005.A005448;

/**
 * A332005
 * @author Gregory Morse
 */
public class A332005 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A332005() {
    super(new A005448());
  }
}
