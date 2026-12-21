package irvine.oeis.a163;

/**
 * A163235 Two-dimensional Binary Reflected Gray Code, transposed version: a(i,j) = bits of binary expansion of A003188(j) interleaved with that of A003188(i).
 * @author Gregory Morse
 */
public class A163235 extends A163233 {

  /** Construct the sequence. */
  public A163235() {
    super(true, false);
  }
}
