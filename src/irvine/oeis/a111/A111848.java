package irvine.oeis.a111;

/**
 * A111848 Matrix log of triangle A111845, which shifts columns left and up under matrix 4th power; these terms are the result of multiplying each element in row n and column k by (n-k)!.
 * @author Gregory Morse
 */
public class A111848 extends A111810 {

  /** Construct the sequence. */
  public A111848() {
    super(new A111845());
  }
}
