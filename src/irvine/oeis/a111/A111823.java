package irvine.oeis.a111;

/**
 * A111823 Matrix log of triangle A111820, which shifts columns left and up under matrix 5th power; these terms are the result of multiplying each element in row n and column k by (n-k)!.
 * @author Gregory Morse
 */
public class A111823 extends A111810 {

  /** Construct the sequence. */
  public A111823() {
    super(new A111820());
  }
}
