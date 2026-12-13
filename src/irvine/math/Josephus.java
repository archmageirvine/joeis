package irvine.math;

import java.util.function.IntToLongFunction;

import irvine.math.z.Z;

/**
 * Positions in a circular Josephus elimination with a prescribed counting step.
 * @author Gregory Morse
 */
public final class Josephus {

  private Josephus() {
  }

  /**
   * Return the original position of an eliminated person.
   * Each step includes the person removed; counting resumes at the next person.
   * @param n number of people
   * @param k elimination number, from 1 to n
   * @param step positive counting step as a function of the elimination number
   * @return the 1-based position
   */
  public static int eliminated(final int n, final int k, final IntToLongFunction step) {
    long r = (step.applyAsLong(k) - 1) % (n - k + 1);
    for (int j = k - 1; j > 0; --j) {
      final int size = n - j + 1;
      r = (r + step.applyAsLong(j) % size) % size;
    }
    return (int) r + 1;
  }

  /**
   * Return the elimination number of the person initially at the counting start.
   * @param n number of people
   * @param step positive counting step as a function of the elimination number
   * @return the 1-based elimination number
   */
  public static int firstRank(final int n, final IntToLongFunction step) {
    int r = 0;
    for (int j = 1; j < n; ++j) {
      final int size = n - j + 1;
      final int removed = (int) ((step.applyAsLong(j) - 1) % size);
      if (r == removed) {
        return j;
      }
      r = Math.floorMod(r - removed - 1, size);
    }
    return n;
  }

  /**
   * Return the complete elimination order as a zero-based permutation.
   * @param n number of people
   * @param step positive counting step as a function of the elimination number
   * @return the elimination order
   */
  public static int[] permutation(final int n, final IntToLongFunction step) {
    final int[] p = new int[n];
    for (int k = 0; k < n; ++k) {
      p[k] = eliminated(n, k + 1, step) - 1;
    }
    return p;
  }

  /**
   * Return the survivor for a fixed arbitrary-precision count.
   * @param n number of people
   * @param step positive counting step
   * @return the 1-based position
   */
  public static int survivor(final int n, final Z step) {
    long r = 0;
    for (long size = 2; size <= n; ++size) {
      r = (r + step.mod(size)) % size;
    }
    return (int) r + 1;
  }

  /**
   * Return the survivor when counting n on every step, reversing after each elimination.
   * @param n number of people
   * @return the 1-based position
   */
  public static int reversingSurvivor(final int n) {
    long r = 0;
    for (long size = 2; size <= n; ++size) {
      r = (n - 2L - r) % size;
    }
    return (int) r + 1;
  }
}
