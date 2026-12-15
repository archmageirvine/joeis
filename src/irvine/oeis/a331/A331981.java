package irvine.oeis.a331;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a000.A000040;

/**
 * A331981
 * @author Gregory Morse
 */
public class A331981 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A331981() {
    super(new A000040().skip());
  }
}
