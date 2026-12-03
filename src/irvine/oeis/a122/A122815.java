package irvine.oeis.a122;

/**
 * A122815 Terms in A122375 that differ from corresponding term in A122810.
 * @author Gregory Morse
 */
public class A122815 extends DivisorSignatureComparison {

  /** Construct the sequence. */
  public A122815() {
    super(new A122375(), new A122810());
  }
}
