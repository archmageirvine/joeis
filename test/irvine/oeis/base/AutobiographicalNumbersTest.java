package irvine.oeis.base;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class AutobiographicalNumbersTest extends TestCase {

  public void testFixed() {
    final AutobiographicalNumbers seq = new AutobiographicalNumbers(4, true);
    assertEquals(7, seq.size());
    assertEquals(Z.valueOf(10213223), seq.a(5));
  }

  public void testCycles() {
    assertEquals(7, new AutobiographicalNumbers(3, true).size());
    assertEquals(10, new AutobiographicalNumbers(3, false).size());
  }
}
