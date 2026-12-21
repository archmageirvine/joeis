package irvine.oeis.a111;

/**
 * A111818 Matrix log of triangle A078536, which shifts columns left and up under matrix 4th power; these terms are the result of multiplying each element in row n and column k by (n-k)!.
 * @author Gregory Morse
 */
public class A111818 extends A111810 {

  /** Construct the sequence. */
  public A111818() {
    super(new A111820(4, 0));
  }
}
