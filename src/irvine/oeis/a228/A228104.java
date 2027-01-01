package irvine.oeis.a228;

import irvine.oeis.a051.A051037;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A228104 Numbers of form 2^(2i-1)*3^j, with i,j &gt; 0.
 * @author Gregory Morse
 */
public class A228104 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A228104() {
    super(1, new A051037(new int[] {3, 4}), n -> n.multiply(6));
  }
}
