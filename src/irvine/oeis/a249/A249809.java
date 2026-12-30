package irvine.oeis.a249;

/**
 * A249809 Irregular table read by rows: T(n, k) is the number of times prime p_k has occurred as the smallest prime factor of numbers 1 .. n. (T(1,1) = 0, and for each n &gt; 1, k = 1 .. A000720(n)).
 * @author Gregory Morse
 */
public class A249809 extends A249808 {

  /** Construct the sequence. */
  public A249809() {
    super(true);
  }
}
