package irvine.oeis.a356;

/**
 * A356851 a(1) = 1, a(2) = 2, a(3) = 4; for n &gt; 3, a(n) is the smallest positive number not occurring earlier such that a(n) shares a factor with the previous Omega(a(n)) terms.
 * @author Gregory Morse
 */
public class A356851 extends A356850 {

  /** Construct the sequence. */
  public A356851() {
    super(true, false);
  }
}
