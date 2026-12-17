package irvine.oeis.a393;

import junit.framework.TestCase;

/**
 * Check the run lengths against the full integer coefficients.
 * @author Gregory Morse
 */
public class A393868Test extends TestCase {

  public void testParity() {
    final A393866 source = new A393866();
    final A393868 runs = new A393868();
    boolean odd = true;
    int left = 0;
    for (int i = 0; i < 50; ++i) {
      if (left == 0) {
        left = runs.next().intValueExact();
      }
      assertEquals(odd, source.next().isOdd());
      if (--left == 0) {
        odd = !odd;
      }
    }
  }
}
