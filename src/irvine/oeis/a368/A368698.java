package irvine.oeis.a368;

import irvine.oeis.a005.A005940;
import irvine.oeis.a344.A344005;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A368698 a(n) is the smallest positive k such that A005940(1+n) divides the oblong number k*(k+1).
 * @author Gregory Morse
 */
public class A368698 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A368698() {
    super(0, new A005940(), A344005::leastIndex);
  }
}
