package irvine.oeis.a268;

/**
 * A268346 Number of partitions of (3, n) into a sum of distinct pairs.
 * @author Gregory Morse
 */
public class A268346 extends A268345 {

  /** Construct the sequence. */
  public A268346() {
    super(new long[] {2, 1, -1, -1, -1, 1}, new long[] {1, -1, -1, 0, 1, 1, -1});
  }
}
