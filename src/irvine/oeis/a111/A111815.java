package irvine.oeis.a111;

/**
 * A111815 Matrix log of triangle A078122, which shifts columns left and up under matrix cube; these terms are the result of multiplying each element in row n and column k by (n-k)!.
 * @author Gregory Morse
 */
public class A111815 extends A111810 {

  /** Construct the sequence. */
  public A111815() {
    super(new A111820(3, 0));
  }
}
