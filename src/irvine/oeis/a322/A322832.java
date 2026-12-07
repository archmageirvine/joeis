package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.a206.A206224;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A322832 Values x + y, where the ordered pairs (x,y) are sorted first by maximal coordinate and then lexicographically.
 * @author Gregory Morse
 */
public class A322832 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A322832() {
    super(0, new A206224(), (n, v) -> Z.valueOf(n).subtract(v));
  }
}
