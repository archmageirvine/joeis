package irvine.oeis.a166;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A166981Test extends TestCase {

  public void testIntersection() {
    // The first 49 terms agree with A004394, but 1163962800 is not highly composite.
    assertEquals(Z.valueOf(1396755360), new A166981().skip(49).next());
  }
}
