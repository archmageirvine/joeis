package irvine.oeis.a111;

/**
 * A111813 Matrix log of triangle A078121, which shifts columns left and up under matrix square; these terms are the result of multiplying each element in row n and column k by (n-k)!.
 * @author Gregory Morse
 */
public class A111813 extends A111810 {

  /** Construct the sequence. */
  public A111813() {
    super(new A111820(2, 0));
  }
}
