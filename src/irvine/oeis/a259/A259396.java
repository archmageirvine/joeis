package irvine.oeis.a259;

import irvine.oeis.a080.A080378;
import irvine.oeis.transform.RunLengthTransform;

/**
 * A259396 Length of runs of identical terms in A080378.
 * @author Gregory Morse
 */
public class A259396 extends RunLengthTransform {

  /** Construct the sequence. */
  public A259396() {
    super(1, new A080378());
  }
}
