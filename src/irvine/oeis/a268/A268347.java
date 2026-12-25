package irvine.oeis.a268;

/**
 * A268347 Number of partitions of (4, n) into a sum of distinct pairs.
 * @author Gregory Morse
 */
public class A268347 extends A268345 {

  /** Construct the sequence. */
  public A268347() {
    super(new long[] {2, 3, 0, -1, -4, -2, 1, 1, 2, -1}, new long[] {1, -1, -1, 0, 0, 2, 0, 0, -1, -1, 1});
  }
}
