package irvine.oeis.a306;

import irvine.oeis.PrependSequence;
import irvine.oeis.a156.A156256;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A306323 Break up the Kolakoski sequence A000002 into pieces by inserting a space between every pair of equal terms; sequence gives lengths of successive pieces.
 * @author Gregory Morse
 */
public class A306323 extends PrependSequence {

  /** Construct the sequence. */
  public A306323() {
    super(1, new SimpleTransformSequence(1, new A156256(), k -> k.add(2)), 2);
  }
}
