package irvine.oeis.a331;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a008.A008578;

/**
 * A331926
 * @author Gregory Morse
 */
public class A331926 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A331926() {
    super(new A008578());
  }
}
