package irvine.oeis;

import irvine.math.z.Z;

/**
 * Counts of parking functions by the number of cars unable to park.
 * @author Gregory Morse
 */
public final class DefectiveParkingFunctions {

  private DefectiveParkingFunctions() { }

  private static Z atLeast(final int n, final int k) {
    if (k == 0) {
      return Z.valueOf(n).pow(n);
    }
    if (k >= n) {
      return Z.ZERO;
    }
    Z sum = Z.valueOf(n - k).pow(n);
    Z choose = Z.ONE;
    for (int j = 1; j < n - k; ++j) {
      choose = choose.multiply(n - j + 1L).divide(j);
      sum = sum.add(choose.multiply(Z.valueOf(k + j).pow(j - 1)).multiply(Z.valueOf(n - k - j).pow(n - j)).multiply(k));
    }
    return sum;
  }

  /**
   * Count preference lists with exactly the specified number of unsuccessful cars.
   * @param n number of cars and spaces
   * @param k number of cars unable to park
   * @return the number of lists
   */
  public static Z count(final int n, final int k) {
    return atLeast(n, k).subtract(atLeast(n, k + 1));
  }
}
