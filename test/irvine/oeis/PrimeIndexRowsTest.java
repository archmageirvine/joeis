package irvine.oeis;

import java.util.Arrays;

import junit.framework.TestCase;

/**
 * Test prime index row transformations.
 * @author Gregory Morse
 */
public class PrimeIndexRowsTest extends TestCase {

  public void testRows() {
    final int[] p = {5, 5, 2};
    assertEquals(0, PrimeIndexRows.squareFree(p).length);
    assertTrue(Arrays.equals(new int[] {1, 4, 2}, PrimeIndexRows.augmented(p)));
    assertTrue(Arrays.equals(new int[] {0, 5, 0, 2}, PrimeIndexRows.alternating(p, false)));
    assertTrue(Arrays.equals(new int[] {5, -3}, PrimeIndexRows.alternating(new int[] {5, 2}, true)));
    assertTrue(Arrays.equals(new int[] {2, 5}, PrimeIndexRows.minima(PrimeIndexRows.reverse(p))));
  }
}
