package irvine.oeis.a331;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a056.A056911;

/**
 * A331982
 * @author Gregory Morse
 */
public class A331982 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A331982() {
    super(new A056911());
  }
}
